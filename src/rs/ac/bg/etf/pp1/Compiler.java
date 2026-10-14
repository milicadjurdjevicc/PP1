package rs.ac.bg.etf.pp1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import org.apache.log4j.Appender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

import java_cup.runtime.Symbol;
import rs.ac.bg.etf.pp1.ast.Program;
import rs.ac.bg.etf.pp1.util.Log4JUtils;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class Compiler {

	static {
		DOMConfigurator.configure(Log4JUtils.instance().findLoggerConfigFile());
		Log4JUtils.instance().prepareLogFile(Logger.getRootLogger());
	}

	private static void setLogFile(String fileName) {
		Logger root = Logger.getRootLogger();

		Appender appender = root.getAppender("file");
		if (appender instanceof FileAppender) {
			FileAppender fa = (FileAppender) appender;
			fa.setFile(fileName);
			fa.activateOptions();
		}
	} 

	public static void main(String[] args) throws Exception {

		Logger log = Logger.getLogger(Compiler.class);

		Reader br = null;
		try {
			String testFileName = args[0];
			File sourceCode = new File(testFileName);
			log.info("Compiling source file: " + sourceCode.getAbsolutePath());

			String astFileName = "";
			int filenameStartIndex = testFileName.lastIndexOf('/');
			int filenameEndIndex = testFileName.lastIndexOf('.');

			while (filenameStartIndex < filenameEndIndex-1) {
				astFileName += testFileName.charAt(++filenameStartIndex);
			}
		
			astFileName = "ast_print/" + astFileName + ".txt";

			setLogFile(astFileName);
			

			br = new BufferedReader(new FileReader(sourceCode));
			Yylex lexer = new Yylex(br);

			MJParser p = new MJParser(lexer);
			Symbol s = p.parse(); // pocetak parsiranja

			Program prog = (Program) (s.value);
			
			Tab.init();
			Tab.insert(Obj.Type, "bool", new Struct(Struct.Bool));
			
			// ispis sintaksnog stabla
			log.info(prog.toString(""));
			log.info("===================================");
			
			SemanticAnalyzer sa = new SemanticAnalyzer();
			sa.init();
			prog.traverseBottomUp(sa);
			
			log.info("===================================");
			
			MyDumpVisitor stv = new MyDumpVisitor();
			Tab.dump(stv);
			
			if(!sa.errorDetected){
//				System.out.println("SVE JE OKEJ");
				File objFile = new File("test/program.obj");
				if(objFile.exists()) objFile.delete();
				
				CodeGenerator codeGenerator = new CodeGenerator();
				codeGenerator.init(sa.getNvars());
				prog.traverseBottomUp(codeGenerator);
				Code.dataSize = codeGenerator.getNvars();
				Code.mainPc = codeGenerator.getMainPc();
				Code.write(new FileOutputStream(objFile));
			}


		} finally {
			if (br != null)
				try {
					br.close();
				} catch (IOException e1) {
					log.error(e1.getMessage(), e1);
				}
		}

	}

}
