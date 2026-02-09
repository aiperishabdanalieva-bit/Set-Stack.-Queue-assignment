import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static boolean isAllowed(String x){
        HashSet <String> st=new HashSet<>(Set.of(
                "Aiperi","Aliya", "Kamilla", "Sezim","Alina",
                "Kausar", "Ainazik"
                ));
        if(st.contains(x)){
            return true;
        }
        else{
            return false;
        }
    };
    public static void main(String[] args) {
        //1
        ArrayList<Integer> a= new ArrayList<>(List.of(1,2,2,3,4,4,4,5));
        HashSet<Integer>  ui=new HashSet<>();
        for(int i=0;i<a.size();i++){
            ui.add(a.get(i));
        }
        System.out.println(ui);
        //2
        System.out.println(isAllowed("Aiperi"));
        System.out.println(isAllowed("Sara"));
        //3
        HashSet<Integer> b=new HashSet<>(List.of(1,2,3,4,5,6,7,8));
        System.out.println(b.size());
        b.clear();
        System.out.println(b.isEmpty());
        //4
        HashSet <String> c=new HashSet<>(Set.of(
                "Aiperi","Aliya", "Kamilla", "Sezim","Alina"
        ));
        c.remove("Aiperi");
        System.out.println("Removal succeeded");
        System.out.println(c);
        //5
        HashSet <Integer> set1=new HashSet<>(Set.of(1,2,3,4));
        HashSet <Integer> set2=new HashSet<>(Set.of(5,6,7,8,9));
        set1.addAll(set2);
        System.out.println(set1);
        //6
        HashSet <Integer> setA=new HashSet<>(Set.of(1,2,3,4,5));
        HashSet <Integer> setB=new HashSet<>(Set.of(2,3,4,6,7,8));
        setA.removeAll(setB);
        System.out.println(setA);
        //7
        HashSet <Integer> setX=new HashSet<>(Set.of(1,2,3,4,5));
        HashSet <Integer> setY=new HashSet<>(Set.of(2,3,4,6,7,8));
        setX.retainAll(setY);
        System.out.println(setX);
        //8
        HashSet <Integer> setAA=new HashSet<>(Set.of(1,2,3,4));
        HashSet <Integer> setBB=new HashSet<>(Set.of(1,2,3,4));
        System.out.println(setAA.containsAll(setBB));
        //9
        String d="hello world hello everyone";
        String e="";
        HashSet<String> f=new HashSet<>();
        for(int i=0;i<d.length();i++){
            char to=d.charAt(i);
            if(to==' '){
                f.add(e);
                e="";
            }
            else{
                e+=d.charAt(i);
            }
        }
        f.add(e);
        System.out.println(f);
        //10
        ArrayList <String> g=new ArrayList<>(List.of("Apple","apple","APPLE","banana","BANANA","Banana"));
        HashSet<String> h=new HashSet<>();
        for(int i=0;i<g.size();i++){
            String aa=g.get(i);
            aa=aa.toLowerCase();
            h.add(aa);
        }
        System.out.println(h);
        //11
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        System.out.println(queue.peek());
        System.out.println(queue);
        System.out.println("The queue does not change after using peek");
        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }
        System.out.println(queue);
        System.out.println("After using poll while printing queue is empty");
        //12
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        while (!stack.isEmpty()){
            System.out.println(stack.pop());
        }
        System.out.println(stack);
        System.out.println("Stack is empty after using pop while printing");
        //13
        ArrayDeque<Integer> j=new ArrayDeque<>();
        j.addFirst(4);
        j.addFirst(10);
        j.addLast(7);
        j.addLast(5);
        j.addLast(15);
        j.addFirst(20);
        j.addFirst(1);
        System.out.println(j);
        //14
        ArrayDeque<Integer> k=new ArrayDeque<>();
        System.out.println(k.offerFirst(1));
        System.out.println(k.offerFirst(2));
        System.out.println(k.offerLast(3));
        System.out.println(k.offerLast(4));
        System.out.println(k.offerFirst(5));
        System.out.println(k);
        //15
        ArrayDeque<Integer> l=new ArrayDeque<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        System.out.println(l.peek());
        System.out.println(l.peekFirst());
        System.out.println(l.peekLast());
        l.clear();
        System.out.println(l.peek());
        System.out.println(l.peekFirst());
        System.out.println(l.peekLast());
        //16
        ArrayDeque<Integer> m=new ArrayDeque<>();
        m.add(1);
        m.add(2);
        m.add(3);
        m.add(4);
        m.add(5);
        m.add(6);
        m.add(7);
        m.add(8);
        m.add(9);
        while(!m.isEmpty()){
            System.out.println(m.poll());
            System.out.println(m.pollFirst());
            System.out.println(m.pollLast());
        }
        //17
        ArrayDeque<String> n=new ArrayDeque<>(List.of("a","b","c","b","a"));
        n.removeFirstOccurrence("b");
        System.out.println(n);
        n.removeLastOccurrence("a");
        System.out.println(n);
        //18
        ArrayDeque<Integer> o=new ArrayDeque<>();
        o.add(10);
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.add(25);
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.add(36);
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.add(4);
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.removeLast();
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.add(10);
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.removeFirst();
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        o.remove();
        System.out.println(o.size());
        System.out.println(o.isEmpty());
        //19
        ArrayDeque<String> p=new ArrayDeque<>(List.of("a","b","c","b","a"));
        p.clear();
        System.out.println(p.peek());
        System.out.println(p.isEmpty());
        //20
        ArrayDeque<String> r=new ArrayDeque<>(List.of("m","a","d","a","m"));
        boolean bl=true;
        while(r.size()>1){
            if(r.getFirst()==r.getLast()){
                r.removeFirst();
                r.removeLast();
            }
            else{
                bl=false;
                break;
            }
        }
        if(bl==true){
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not palindrome");
        }
        //21
        ArrayDeque<String> s=new ArrayDeque<>();
        s=addTask(s,"Do hw->Korean",true);
        s=addTask(s,"Go out with friend",false);
        s=addTask(s,"Make a dinner",false);
        s=addTask(s,"Do hw->Math",true);
        s=addTask(s,"Do hw->PL",true);
        System.out.println(s);
        s=processTask(s);
        s=processTask(s);
    }
    /// /if priority==true is high-priority task
    /// if priority==false is normal task
    public static ArrayDeque<String> addTask(ArrayDeque<String> schedule,String task,boolean priority){
             if(priority==true){
                 schedule.addFirst(task);
             }
             else{
                 schedule.addLast(task);
             }
             return schedule;
    }
    public static ArrayDeque<String> processTask(ArrayDeque<String> schedule){
        System.out.println("The task ("+schedule.getFirst()+") is done.");
        schedule.removeFirst();
        return schedule;
    }
}