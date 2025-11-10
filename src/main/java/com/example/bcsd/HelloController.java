package com.example.bcsd;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @ResponseBody
    @GetMapping("/introduce0")
    public String hello() {
        return "안녕하세요 제 이름은 엄성현입니다";
    }

    @GetMapping("/introduce")
    public String hello(@RequestParam(name="name") String name, Model model) {
        model.addAttribute("name", name);
        return "hello";
    }
    @GetMapping("/json")
    @ResponseBody
    public hello3 getJsonDate(){
        return new hello3(23, "엄성현");
    }
    public static class hello3{
        private int age;
        private String name;
        public hello3(int age, String name){
            this.age=age;
            this.name=name;
        }
        public int getAge(){
            return age;
        }
        public String getName(){
            return name;
        }
    }

}
