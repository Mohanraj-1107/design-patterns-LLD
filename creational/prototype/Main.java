package creational.prototype;

class Main {

    public static void main(String[] args) {
        Employee itEmp=new Employee(1,"Ramesh","IT","KVR","678981");
        Employee cseEmp=new Employee(1,"Pavithran","CSE","KVR","678971");
        Employee eceEmp=new Employee(1,"Adams","ECE","KVR","678961");
        
        System.out.println(itEmp.toString());
        System.out.println(cseEmp.toString());
        System.out.println(eceEmp.toString());

        PrototypeRegistry registry=new PrototypeRegistry();
        registry.register("it", itEmp);
        registry.register("cse", cseEmp);
        registry.register("ece", eceEmp);

        Employee itEmp1=(Employee)registry.getProto("it");
        itEmp1.setId(2);
        itEmp1.setName("gogul");
        System.out.println(itEmp1.toString());

        Employee cseEmp1=(Employee)registry.getProto("cse");
        cseEmp1.setId(2);
        cseEmp1.setName("praveen");
        System.out.println(cseEmp1.toString());


        Employee eceEmp1=(Employee)registry.getProto("ece");
        eceEmp1.setId(2);
        eceEmp1.setName("mukilan");
        System.out.println(eceEmp1.toString());

    }
}