package arg.example.spring_rest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserGreetReq {

    @JsonProperty("user_name")
    public String username;
    public String message;




}
