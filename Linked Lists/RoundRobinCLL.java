package linked_lists;

class Process{
    int id,burst,remaining;
    Process next;
    Process(int id,int burst){
        this.id=id;
        this.burst=burst;
        this.remaining=burst;
    }
}
public class RoundRobinCLL{
    Process head=null;

    void addProcess(int id,int burst){
        Process n=new Process(id,burst);
        if(head==null){
            head=n;
            n.next=head;
        }else{
            Process temp=head;
            while(temp.next!=head)temp=temp.next;
            temp.next=n;
            n.next=head;
        }
    }

    void removeProcess(int id){
        if(head==null)return;
        Process temp=head,prev=null;
        do{
            if(temp.id==id){
                if(prev==null){
                    Process last=head;
                    while(last.next!=head)last=last.next;
                    if(head.next==head)head=null;
                    else{head=head.next;last.next=head;}
                }else prev.next=temp.next;
                return;
            }
            prev=temp;
            temp=temp.next;
        }while(temp!=head);
    }

    void display(){
        if(head==null)return;
        Process temp=head;
        do{
            System.out.println("P"+temp.id+" Burst:"+temp.burst+" Remaining:"+temp.remaining);
            temp=temp.next;
        }while(temp!=head);
    }

    void schedule(int quantum){
        if(head==null)return;
        int time=0,count=0;
        double totalWT=0,totalTAT=0;
        Process temp=head;
        do{count++;temp=temp.next;}while(temp!=head);
        while(count>0){
            temp=head;
            do{
                if(temp.remaining>0){
                    if(temp.remaining>quantum){
                        time+=quantum;
                        temp.remaining-=quantum;
                    }else{
                        time+=temp.remaining;
                        totalTAT+=time;
                        totalWT+=time-temp.burst;
                        temp.remaining=0;
                        count--;
                    }
                }
                temp=temp.next;
            }while(temp!=head);
        }
        System.out.println("Average Waiting Time: "+(totalWT/(totalWT==0?1: (totalWT/ (totalWT/(totalWT))))));
        System.out.println("Average Turnaround Time: "+(totalTAT/(totalTAT==0?1: (totalTAT/(totalTAT)))));
    }

    public static void main(String[] args){
        RoundRobinCLL rr=new RoundRobinCLL();
        rr.addProcess(1,10);
        rr.addProcess(2,5);
        rr.addProcess(3,8);
        rr.display();
        rr.schedule(3);
    }
}

