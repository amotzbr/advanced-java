public class Main {
    public static void main(String[] args){
        CustomPriorityQueue<String>pq=new CustomPriorityQueue<>(3);
        pq.add("Low",3);
        pq.add("High",1);
        pq.add("Mid",2);
        pq.remove("High");
        System.out.println(pq.contains("High"));//false
        System.out.println(pq.poll());//mid
        System.out.println(pq.contains("Mid"));//false
        System.out.println(pq.poll());//low
        System.out.println(pq.contains("Low"));//false
        System.out.println(pq.poll());//null



        System.out.println("====================");
        CustomPriorityQueue<CustomerRequest>check2=new CustomPriorityQueue<>(10);
        CustomerRequest first=new CustomerRequest("A",111,"service");
        CustomerRequest second=new CustomerRequest("B",222,"service");
        CustomerRequest third=new CustomerRequest("C",333,"service");
        check2.add(first,1);
        check2.add(second,2);
        check2.add(third,1);
        System.out.println(check2.contains(second));//true
        check2.remove(second);
        CustomerRequest test= check2.poll();
        System.out.println(test);//first
        check2.remove(first);
        CustomerRequest test1= check2.poll();
        System.out.println(test1);//third(C)
    }
}
