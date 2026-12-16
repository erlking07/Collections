
public class Test
{
    public static void main() {
    MyRobustLinkedList list = new MyRobustLinkedList<Integer>();
    for(int i = 0; i < 100; i++) {
        list.add(1);
    }
    Integer a = 1;
    System.out.println((int)list.get(0) == 1);
    for(int i = 0;i < 100; i++) {
    }
    //for(int i = 0; i < 99; i ++)
    //{
    //    queue.dequeue();
    //}
    //for(int i = 0; i < 98; i ++)
    //{
    //    queue.enqueue(1);
    //}
    //queue.enqueue(1);
    System.out.println(list.size());
    System.out.println(list.toString());
}
}