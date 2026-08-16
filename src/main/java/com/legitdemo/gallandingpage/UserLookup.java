package com.legitdemo.gallandingpage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserLookup {

  @GetMapping
  public String getUser(@RequestParam String username) throws Exception {
    Connection connection = DriverManager.getConnection("jdbc:sqlite:app.db");
    Statement statement = connection.createStatement();
    // Vulnerable: unsanitized request param concatenated into SQL query
    var result = statement.executeQuery(
        "select * from users where username = '" + username + "'");
    return result.toString();
  }
}
