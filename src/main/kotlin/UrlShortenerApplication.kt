//package main.kotlin;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class UrlShortenerApplication {
//    public static void main(String[] args) {
//        SpringApplication.run(UrlShortenerApplication.class, args);
//    }
//}

package main.kotlin;

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
open class UrlShortenerApplication

fun main(args: Array<String>) {
        runApplication<UrlShortenerApplication>(*args)
}