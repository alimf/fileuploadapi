package org.alim.fileuploadapi;

import org.springframework.boot.SpringApplication;

public class TestFileuploadapiApplication {

  public static void main(String[] args) {
    SpringApplication.from(FileuploadapiApplication::main).with(TestcontainersConfiguration.class).run(args);
  }

}
