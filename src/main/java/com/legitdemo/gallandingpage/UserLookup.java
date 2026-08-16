package com.legitdemo.gallandingpage;

import java.sql.Connection;
import java.sql.DriverManager;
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
    try (var statement =
        connection.prepareStatement(
            "select id, hostname, ip, mac, status, description from users where username = '"
                + username
                + "'")) {
      var rs = statement.executeQuery();
      return rs.toString();
    }
  }
}
