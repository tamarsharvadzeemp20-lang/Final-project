package org.example.API;

import io.restassured.response.Response;
import org.example.utils.ApiManager;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ApiTests {
    private ApiManager api = new ApiManager("https://api.escuelajs.co/api/v1");


    //როგორც ვნახე არ არის აუცილებელი მომხმარებელს ჰქონდეს უნიკალური სახელი, მეილი, ავატარი...
    //ამიტომაც ვიყენებ გაჰარდკოდებულად სახელებს, პაროლებსა და მეილებს

    
    @Test
    public void getSingleUser() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        Response response = api.get("/users/{id}", headers, 1);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertNotNull(response.jsonPath().getString("email"), "User email is empty");
        Assert.assertNotNull(response.jsonPath().getString("password"), "User password is empty");
        Assert.assertNotNull(response.jsonPath().getString("name"), "User's name is empty");


    }
    @Test
    public void getAllProduct(){
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        Response response = api.get("/products",headers);

        Assert.assertEquals(response.statusCode(), 200);


        Assert.assertNotNull(response.jsonPath().get("[0].id"), "Product doesn't exists");
        Assert.assertNotNull(response.jsonPath().getString("[0].title"), "Title is empty");
        Assert.assertNotNull(response.jsonPath().get("[0].price"), "Price is not available");

    }


    @Test
    public void createUserWithIncorrectEmail() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        Map<String, Object> body = new HashMap<>();
        body.put("name", "Wrong Email");
        body.put("email", "tamsh.com");
        body.put("password", "3456789");
        body.put("avatar", "https://picsum.photos/900");

        Response response = api.post("/users/", headers, body);

        Assert.assertEquals(response.statusCode(), 400);
    }


    @Test
    public void createUserWithoutAvatar (){
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        Map<String, Object> body = new HashMap<>();
        body.put("name", "User  with No Avatar");
        body.put("email","t.sharvadze@emoney.ge");
        body.put("password", "239611");

        Response response = api.post("/users/", headers, body);

        Assert.assertEquals(response.statusCode(), 400);

    }

    @Test
    public void createAndDeleteCategory(){
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "application/json");
        headers.put("Content-Type", "application/json");
        Map<String, Object> body = new HashMap<>();
        body.put ("name","Category that will be deleted");
        body.put ( "image", "https://placeimg.com/640/480/any");

        Response response = api.post("/categories/", headers, body);

        Assert.assertNotNull(response.jsonPath().get("id"),"Category id doesn't exists");
        Assert.assertEquals(response.statusCode(),201);
        Assert.assertNotNull(response.jsonPath().getString("name"),"Category name is not available");
        Assert.assertNotNull(response.jsonPath().getString("image"),"Category image is not available");

        int getCategoryId = response.jsonPath().getInt("id");

        Response delete = api.delete("/categories/"+ getCategoryId);


        Assert.assertEquals(delete.statusCode(),200);



    }

}