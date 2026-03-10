
package com.mycompany.chapater6aop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Chapater6aop {

    public static void main(String[] args) {
       
        var context = new AnnotationConfigApplicationContext(Config.class);
        
        var service = context.getBean(CommentService.class);
        
        Comment c1 = new Comment();
        
        c1.setAuthor("Jai");
        c1.setText("Some text");
        
//        service.publishComment(c1);

// method parameters 

 String value = service.publishComment(c1);
  
        System.out.println(value);
    }
}
