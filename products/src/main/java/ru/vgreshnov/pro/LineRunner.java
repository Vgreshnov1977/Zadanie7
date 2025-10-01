//package ru.vgreshnov.pro;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//import ru.vgreshnov.pro.user.UserService;
//
//@Component
//public class LineRunner implements CommandLineRunner {
//    @Autowired
//    private UserService us;
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        System.out.println(us.findAll());
//        us.create("Иванов");
//        System.out.println(us.find("Иванов"));
//        us.delete("Иванов");
//        System.out.println(us.findAll());
//        us.create("Петров");
//        System.out.println(us.find("Петров"));
//        us.update("Петров", "Чижиков");
//        us.create("Иванов");
//        System.out.println(us.findAll());
//        us.deleteAll();
//        System.out.println(us.findAll());
//    }
//}
