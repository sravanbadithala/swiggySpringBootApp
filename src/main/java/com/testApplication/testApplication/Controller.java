package com.testApplication.testApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
public class Controller {


    private WebClient webClient = WebClient.builder().build();


    @Value("classpath:mock750131.json")
    private Resource resource;

    @Value("classpath:mock509851.json")
    private Resource resource1;

    @Value("classpath:mock151518.json")
    private Resource resource2;

    @Value("classpath:mock795047.json")
    private Resource resource3;


    @Value("classpath:mock925308.json")
    private Resource resource4;


    @Value("classpath:mock234875.json")
    private Resource resource5;
    @Value("classpath:mock658210.json")
    private Resource resource6;
    @Value("classpath:mock151656.json")
    private Resource resource7;

    @GetMapping("/restro/{id}")
    public String getData(@PathVariable("id") String id) throws IOException {
        System.out.println(id);
      String data=  switch (id) {
          case "750131" -> new String(resource.getInputStream().readAllBytes());
          case "509851" -> new String(resource1.getInputStream().readAllBytes());
          case "151518" -> new String(resource2.getInputStream().readAllBytes());
          case "795047" -> new String(resource3.getInputStream().readAllBytes());
          case "925308" -> new String(resource4.getInputStream().readAllBytes());
          case "234875" -> new String(resource5.getInputStream().readAllBytes());
          case "658210" -> new String(resource6.getInputStream().readAllBytes());
          case "151656" -> new String(resource7.getInputStream().readAllBytes());
          default -> "No data with provided id...";
      };
        return data;
    }
    @GetMapping("/data")
    public String getDataFromLocal()  {
        return MockDataVo.RES_DATA;
    }
    @GetMapping("/dataRes")
    public String getDataFromApi()  {
        String str=
        webClient
                .get()
                .uri("https://www.swiggy.com/dapi/menu/pl?page-type=REGULAR_MENU&complete-menu=true&lat=17.38430&lng=78.45830&restaurantId=509851")
               // .header("Accept", "application/json")
                .retrieve()
                .bodyToMono(String.class)
                .block();
        System.out.println("response>>>>>>>>>>"+str);
        return str;
    }
}
