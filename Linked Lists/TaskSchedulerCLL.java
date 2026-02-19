package linked_lists;

class Task{
    int id,priority;
    String name,dueDate;
    Task next;
    Task(int id,String name,int priority,String dueDate){
        this.id=id;
        this.name=name;
        this.priority=priority;
        this.dueDate=dueDate;
    }
}
public class TaskSchedulerCLL{
    Task head=null,current=null;

    void addBeginning(int id,String name,int priority,String dueDate){
        Task n=new Task(id,name,priority,dueDate);
        if(head==null){
            head=n;
            n.next=head;
        }else{
            Task temp=head;
            while(temp.next!=head)temp=temp.next;
            n.next=head;
            temp.next=n;
            head=n;
        }
    }

    void addEnd(int id,String name,int priority,String dueDate){
        Task n=new Task(id,name,priority,dueDate);
        if(head==null){
            head=n;
            n.next=head;
        }else{
            Task temp=head;
            while(temp.next!=head)temp=temp.next;
            temp.next=n;
            n.next=head;
        }
    }

    void addAtPosition(int id,String name,int priority,String dueDate,int pos){
        if(pos==1){addBeginning(id,name,priority,dueDate);return;}
        Task temp=head;
        for(int i=1;temp.next!=head&&i<pos-1;i++)temp=temp.next;
        Task n=new Task(id,name,priority,dueDate);
        n.next=temp.next;
        temp.next=n;
    }

    void remove(int id){
        if(head==null)return;
        Task temp=head,prev=null;
        do{
            if(temp.id==id){
                if(prev==null){
                    Task last=head;
                    while(last.next!=head)last=last.next;
                    if(head.next==head)head=null;
                    else{
                        head=head.next;
                        last.next=head;
                    }
                }else prev.next=temp.next;
                return;
            }
            prev=temp;
            temp=temp.next;
        }while(temp!=head);
    }

    void viewNext(){
        if(head==null)return;
        if(current==null)current=head;
        System.out.println(current.id+" "+current.name+" "+current.priority+" "+current.dueDate);
        current=current.next;
    }

    void display(){
        if(head==null)return;
        Task temp=head;
        do{
            System.out.println(temp.id+" "+temp.name+" "+temp.priority+" "+temp.dueDate);
            temp=temp.next;
        }while(temp!=head);
    }

    void searchByPriority(int p){
        if(head==null)return;
        Task temp=head;
        do{
            if(temp.priority==p)
                System.out.println(temp.id+" "+temp.name+" "+temp.priority+" "+temp.dueDate);
            temp=temp.next;
        }while(temp!=head);
    }

    public static void main(String[] args){
        TaskSchedulerCLL t=new TaskSchedulerCLL();
        t.addBeginning(1,"TaskA",1,"20-02-2026");
        t.addEnd(2,"TaskB",2,"21-02-2026");
        t.addAtPosition(3,"TaskC",1,"22-02-2026",2);
        t.display();
        t.viewNext();
        t.searchByPriority(1);
        t.remove(2);
        t.display();
    }
}

