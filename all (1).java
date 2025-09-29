import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Employee e1 = new Programmer();
        Employee e2 = new Designer();
        Employee e3 = new Tester();

        e1.work(); 
        e2.work(); 
        e3.work();
    }
} 
    class Employee {
    void work() {
        System.out.println("Сотрудник работает");
    }
}
    class Programmer extends Employee {
    @Override
    void work() {
        System.out.println("Программист пишет код.");
    }
}

    class Designer extends Employee {
    @Override
    void work() {
        System.out.println("Дизайнер рисует макет.");
    }
}
    class Tester extends Employee {
    @Override
    void work() {
        System.out.println("Тестировщик проверяет программу.");
    }
}
