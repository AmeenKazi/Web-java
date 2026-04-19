package com.sunbeam.dmc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

import com.sunbeam.dmc.bank.*;


@Import(AppConfig.class)
@SpringBootApplication
public class Assigno42Application implements CommandLineRunner{

	private final SpELTest spELTest;
	private final ConsoleLoggerImpl consoleLoggerImpl;

	Assigno42Application(ConsoleLoggerImpl consoleLoggerImpl, SpELTest spELTest) {
        this.consoleLoggerImpl = consoleLoggerImpl;
        this.spELTest = spELTest;
	}
	public static void main(String[] args) {
		SpringApplication.run(Assigno42Application.class, args);
	}

	
	@Autowired
	private ApplicationContext ctx;

	@Override
	public void run(String... args) throws Exception {
		Logger consoleLogger = ctx.getBean(ConsoleLoggerImpl.class);
		// consoleLogger.log("Log Message 5");

		Logger fileLogger = ctx.getBean(FileLoggerImpl.class);
		// fileLogger.log("Log Message 6");

		Logger logger = (Logger) ctx.getBean("cl"); // Error --> @Primary on some logger impl.
		// logger.log("Log Message 7");

		//Error: Field logger in com.bank.AccountImpl required a single bean, but 2 were found:
		
		Account acc = ctx.getBean(Account.class);
		// acc.setLogger(consoleLoggerImpl);
		// acc.setLogger(fileLogger);
		// acc.setLogger(logger);

		System.out.println("acc -- " + acc); // 40000
		acc.deposit(4000);
		System.out.println("acc -- " + acc); // 44000
		acc.withdraw(3000);
		System.out.println("acc -- " + acc); // 41000

		SpELTest test = ctx.getBean(SpELTest.class);
		test.displayInfo();
	}
}
