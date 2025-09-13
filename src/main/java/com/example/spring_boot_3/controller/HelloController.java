package com.example.spring_boot_3.controller;

import java.io.IOException;
import java.io.Writer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.samskivert.mustache.Mustache.Lambda;
import com.samskivert.mustache.Template.Fragment;

import lombok.AllArgsConstructor;
import lombok.Data;

@Controller
public class HelloController {
  
  private boolean flag = false;
  
  @RequestMapping( "/" )
  public ModelAndView index( ModelAndView mav ) {
    mav.setViewName( "index" );
    mav.addObject( "msg", "<h2>メッセージだよ。</h2>" );
    
    String html = """
      <div class="border border-primary">
        <h2>Message</h2>
        <p>This is sample message!</p>
      </div>
      """;
    mav.addObject( "html", html );
    
    flag = !flag;
    mav.addObject( "flag", flag );
    mav.addObject( "msg2", "メッセージを表示します。" );
    
    MyData[] data = new MyData[] {
      new MyData( "Taro", 39 ),
      new MyData( "Hanako", 28 ),
      new MyData( "Sachiko", 17 )
    };
    mav.addObject( "data", data );
    
    mav.addObject( "title", "ラムダ式のサンプル" );
    mav.addObject( "msg3", "これはラムダ式を利用してメッセージを表示したものです。" );
    Lambda fn = new Lambda() {
      public void execute( Fragment frag, Writer out ) throws IOException {
        out.write( "<div class=\"alert alert-primary\">" );
        frag.execute( out );
        out.write( "</div>" );
      }
    };
    mav.addObject( "fn", fn );
   
    return mav;
  }
  
  
  @Data
  @AllArgsConstructor
  class MyData {
    private String name;
    private int age;
    
    public String toString() {
      return String.format( "{Name: %s, age:%d}", name, age );
    }
  }

}
