
package com.mycompany.chapater6aop;

import java.util.logging.Logger;
import org.springframework.stereotype.Service;

@Service
public class CommentService {
    
    private Logger logger = Logger.getLogger(CommentService.class.getName());
    
//        public void publishComment(Comment comment) { 
//            
//       logger.info("Publishing comment:" + comment.getText());
//       
//}
        
        public String publishComment(Comment comment){
        
            logger.info("Publishing comment:" + comment.getText());
            
            return "Success";
        }

}
