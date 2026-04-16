package com.example.demo;

import java.util.*;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class DemoApplication {

	public static void main(String[] args) {
		AbstractApplicationContext context =
        new ClassPathXmlApplicationContext("beans.xml");

// Account a = (Account)context.getBean("acc2");
// System.out.println(a);
// Car car = (Car) context.getBean("car1");
//         car.drive();
		// Student s= (Student)context.getBean("student");
		// System.out.println(s);
		// Items i1 = (Items) context.getBean("item");
        // Items i2 = (Items) context.getBean("item");

        // System.out.println(i1);
        // System.out.println(i2);

        // System.out.println(i1 == i2);

		// Employee e= (Employee)context.getBean("emplifecycle");

		// System.out.println(e);
		// context.registerShutdownHook();


		CustomerService service =
            (CustomerService) context.getBean("service");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.Deposit 3.Withdraw 4.Transfer 5.ShowAll 6.Search 7.Exit");
            int ch = sc.nextInt();

            switch(ch) {

                case 1:
                    Customer c = new Customer();
                    System.out.print("ID: "); c.setCustomerId(sc.nextInt());
                    System.out.print("Name: "); c.setName(sc.next());
                    System.out.print("AccNo: "); c.setAccNo(sc.nextInt());
                    System.out.print("Balance: "); c.setBalance(sc.nextDouble());
                    service.add(c);
                    break;

                case 2:
                    System.out.print("AccNo: ");
                    service.deposit(sc.nextInt(), sc.nextDouble());
                    break;

                case 3:
                    System.out.print("AccNo: ");
                    service.withdraw(sc.nextInt(), sc.nextDouble());
                    break;

                case 4:
                    System.out.print("From Acc: ");
                    int from = sc.nextInt();
                    System.out.print("To Acc: ");
                    int to = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    service.transfer(from, to, amt);
                    break;

                case 5:
                    service.showAll().forEach(System.out::println);
                    break;

                case 6:
                    System.out.println(service.find(sc.nextInt()));
                    break;

                case 7:
                    System.exit(0);
            }
        
		}
	}

}
