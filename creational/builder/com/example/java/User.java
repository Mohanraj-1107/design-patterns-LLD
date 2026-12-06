package creational.builder.com.example.java;

public class User {

    private String name;
    private long id;
    private String address;
    private String phone;

    public String getName() {
		return name;
	}

	public long getId() {
		return id;
	}

	public String getAddress() {
		return address;
	}

	public String getPhone() {
		return phone;
	}

    private User(UserBuilder builder){
        this.name=builder.name;
        this.id=builder.id;
        this.address=builder.address;
        this.phone=builder.phone;
    }

    public static class UserBuilder{
        private String name;
        private long id;
        private String address;
        private String phone;

		public UserBuilder setName(String name) {
			this.name = name;
            return this;
		}
		public UserBuilder setId(long id) {
			this.id = id;
            return this;
		}
		public UserBuilder setAddress(String address) {
			this.address = address;
            return this;
		}
		public UserBuilder setPhone(String phone) {
			this.phone = phone;
            return this;
		}
        public User build(){
            return new User(this);
        }
    }
}
