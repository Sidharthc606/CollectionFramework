package org.example;

import org.example.entity.BankAccount;
import org.example.entity.Employee;
import org.example.service.BankAccountService;
import org.example.service.BankAccountServiceImpl;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int divide(int a,int b){
        int division=0;
        int[] nums= {1,2,3,4,5,6};

        try{
            division = a/b;
            System.out.println("element at index 6"+nums[6]);
        } catch (ArithmeticException e){
            System.out.println("Zero is not allowed ");
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ubiubiu");
            e.printStackTrace();
            e.getMessage();
        }
        return division;
    }
    public static void main(String[] args) {

//        System.out.println(divide(10,2));
        BankAccountService bankAccountService=new BankAccountServiceImpl();

        BankAccount bankAccount=new BankAccount(101,"Sidharth",999L,5000.0);
        System.out.println("Balance: "+bankAccountService.checkBalance(bankAccount));
        System.out.println("After withdrawing: "+500+" Remaining Balance: " +bankAccountService.withDraw(bankAccount,500));
        System.out.println("After withdrawing: "+500+" Again Remaining Balance: " +bankAccountService.withDraw(bankAccount,500));

        System.out.println("Depositing : "+500+" | Balance: "+bankAccountService.deposit(bankAccount,5000));

        System.out.println("Depositing : "+500+" | Balance: "+bankAccountService.deposit(bankAccount,120000));

        List<Employee> employeeList=new ArrayList<>();
        employeeList.add(new Employee("Sidharth",1023,"Software Engineer",2000));
        employeeList.add(new Employee("Jai",1024,"BA",2500));
        employeeList.add(new Employee("Arjun",1025,"Fullstack",1800));
        employeeList.add(new Employee("Sujal",1026,"BA",1900));
        employeeList.add(new Employee("Utsav",1027,"Data Science",1500));

        System.out.println("Before Sorting: "+employeeList);

//        Collections.sort(employeeList);
        Collections.sort(employeeList,(e1,e2)->e1.getName().compareTo(e2.getName()));
        System.out.println("After Sorting: "+employeeList);


        List<Employee> employees = new LinkedList<>();
        employees.add(new Employee("Sidharth",1023,"Software Engineer",2000));
        employees.add(new Employee("Jai",1024,"BA",2500));
        employees.add(new Employee("Arjun",1025,"Fullstack",1800));

        System.out.println("Employees: "+employees);

        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("Australia");
        countries.add("India");
        System.out.println("Countries: "+countries);

        //Contains in Sorted format
        TreeSet<String> states = new TreeSet<>();
        states.add("Rajasthan");
        states.add("Punjab");
        states.add("Maharashtra");
        System.out.println(states);

        Stack<Integer> numbers=new Stack<>();
        numbers.push(5);
        numbers.push(3);
        numbers.push(9);
        System.out.println(numbers);
        numbers.pop();
        System.out.println(numbers);

        //Array deque
        Queue<Integer> num = new ArrayDeque<>();
        num.add(5);
        num.add(3);
        num.add(2);
        num.add(9);
        System.out.println(num);
        System.out.println(num.peek());

        HashSet<Employee> employeeHashSet=new HashSet<>();
        employeeHashSet.add(new Employee("Sidharth",1023,"Software Engineer",2000));
        employeeHashSet.add(new Employee("Jai",1024,"BA",2500));
        employeeHashSet.add(new Employee("Sidharth",1023,"Software Engineer",2000));
        System.out.println("Employee HashSet: "+employeeHashSet);

        //Priority Queue
        Queue<Integer> nums = new PriorityQueue<>();
        nums.add(5);
        nums.add(3);
        nums.add(2);
        nums.add(9);
        System.out.println(nums);
        System.out.println(nums.peek());
    }
}