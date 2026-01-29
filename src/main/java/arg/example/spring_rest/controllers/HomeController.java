package arg.example.spring_rest.controllers;


import arg.example.spring_rest.UserGreetReq;
import org.springframework.web.bind.annotation.*;

@RestController //annotation to make POJO a rest based controller
public class HomeController {

    /***
     * GET , to get info and return "Hello"
     */
    @GetMapping("/")
    public String index(){
        return "Hello from spring boot";
    }


    // GET /greet?name=Username
    @GetMapping("/greet")
    public String greet(@RequestParam("name") String name){
        return "Greetings from spring boot to "+name;
    }

    // GET/greet?n=Manoj&m=Hi
    @GetMapping("/greetWithMsg")
    public String greetWithMsg(@RequestParam("n") String name,
                               @RequestParam(required = false ,defaultValue = "Hello",name = "m") String msg){
        return "Greetings to "+name+ " "+msg;
    }

    @GetMapping("/greet/{name}")
    public String greetWithName(@PathVariable("name") String name){
        return "Greetings from spring boot to "+name;
    }

    @GetMapping("/hello/{no}")
    public String greetWithName(@PathVariable("no") int no){
        return "Greetings from spring boot to "+no;
    }

    @PostMapping("users/greet")
    public String greetUser(@RequestBody UserGreetReq request){
        return request.message+ request.username ;
    }

}
