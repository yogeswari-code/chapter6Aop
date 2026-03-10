
package com.mycompany.chapater6aop;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages="com.mycompany.chapater6aop")
@EnableAspectJAutoProxy
public class Config {
    
}
