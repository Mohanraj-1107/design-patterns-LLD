package creational.builder.com.example.java;

public class Main{

    public static void main(String[] args) {
        User newUser=new User.UserBuilder().setId(10).setName("User1")
                              .setAddress("Bangalore").setPhone("9987213365")
                              .build();
        System.out.println(newUser.getId());
        System.out.println(newUser.getName());
        System.out.println(newUser.getAddress());
        System.out.println(newUser.getPhone());
    }
}
