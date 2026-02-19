package linked_lists;

class State{
    String text;
    State next,prev;
    State(String text){this.text=text;}
}
public class TextEditorDLL{
    State head=null,tail=null,current=null;
    int size=0,limit=10;

    void addState(String text){
        State n=new State(text);
        if(current!=tail){
            while(tail!=current){
                tail=tail.prev;
                tail.next=null;
                size--;
            }
        }
        if(head==null){
            head=tail=current=n;
        }else{
            tail.next=n;
            n.prev=tail;
            tail=n;
            current=n;
        }
        size++;
        if(size>limit){
            head=head.next;
            head.prev=null;
            size--;
        }
    }

    void undo(){
        if(current!=null&&current.prev!=null)
            current=current.prev;
    }

    void redo(){
        if(current!=null&&current.next!=null)
            current=current.next;
    }

    void display(){
        if(current!=null)
            System.out.println("Current Text: "+current.text);
    }

    public static void main(String[] args){
        TextEditorDLL t=new TextEditorDLL();
        t.addState("Hello");
        t.addState("Hello World");
        t.addState("Hello World!!!");
        t.display();
        t.undo();
        t.display();
        t.redo();
        t.display();
    }
}

