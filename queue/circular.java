package queue;

public class circular {
    public static  class Queue{
       static  int arr[];
       static  int size;
      static   int rear=-1;
       static  int front=-1;
        Queue(int n){
            arr=new int[n];
            size=n;
            rear=-1;
            front=-1;

        }
        public static boolean isFull(){
            return (rear+1)%size==front;

        }
        public static boolean isempty(){
            return front==-1;
        }
//        add
        public static void add( int data){
            if(isFull()){
                System.out.println("queue is full");
                return;
            }
            if(isempty()){
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear]=data;

        }
//        remove
        public static int remove(){
            int result=arr[front];
            if(rear==front){
                return front=rear=-1;
            }else{
                front=(front+1)%size;
                return result;
            }
        }
//        peek
        public static int peek(){
            if(isempty()){
                System.out.println("queue is empty");
            };
            return arr[front];
        }


    }

    public static void main(String[] args) {
        Queue q=new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.peek());//1

        q.add(4);
        System.out.println(q.peek());//2
        System.out.println(q.remove());
        q.add(5);
        System.out.println(q.peek());
       q.add(6);
        System.out.println(q.peek());


    }
}
