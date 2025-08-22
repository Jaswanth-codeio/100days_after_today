package com.example.datefinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
@RestController
public class MyController
{
    @GetMapping("/")
    public String get100day()
    {
       LocalDate date=LocalDate.now();
       date=date.plusDays(100);
       DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy");
       return date.format(format);
    }
}

