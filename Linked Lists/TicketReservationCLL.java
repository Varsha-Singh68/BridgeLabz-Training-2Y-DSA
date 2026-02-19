package linked_lists;

class Ticket{
    int id,seat;
    String customer,movie,time;
    Ticket next;
    Ticket(int id,String customer,String movie,int seat,String time){
        this.id=id;
        this.customer=customer;
        this.movie=movie;
        this.seat=seat;
        this.time=time;
    }
}
public class TicketReservationCLL{
    Ticket head=null;

    void addTicket(int id,String customer,String movie,int seat,String time){
        Ticket n=new Ticket(id,customer,movie,seat,time);
        if(head==null){
            head=n;
            n.next=head;
        }else{
            Ticket temp=head;
            while(temp.next!=head)temp=temp.next;
            temp.next=n;
            n.next=head;
        }
    }

    void removeTicket(int id){
        if(head==null)return;
        Ticket temp=head,prev=null;
        do{
            if(temp.id==id){
                if(prev==null){
                    Ticket last=head;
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
        Ticket temp=head;
        do{
            System.out.println(temp.id+" "+temp.customer+" "+temp.movie+" Seat:"+temp.seat+" "+temp.time);
            temp=temp.next;
        }while(temp!=head);
    }

    void search(String customer,String movie){
        if(head==null)return;
        Ticket temp=head;
        do{
            if((customer!=null&&temp.customer.equalsIgnoreCase(customer))||
               (movie!=null&&temp.movie.equalsIgnoreCase(movie)))
                System.out.println(temp.id+" "+temp.customer+" "+temp.movie+" Seat:"+temp.seat+" "+temp.time);
            temp=temp.next;
        }while(temp!=head);
    }

    int count(){
        if(head==null)return 0;
        int c=0;
        Ticket temp=head;
        do{c++;temp=temp.next;}while(temp!=head);
        return c;
    }

    public static void main(String[] args){
        TicketReservationCLL tr=new TicketReservationCLL();
        tr.addTicket(1,"Aman","Avatar",12,"10AM");
        tr.addTicket(2,"Riya","Inception",15,"1PM");
        tr.display();
        System.out.println("Total Tickets: "+tr.count());
        tr.search("Aman",null);
        tr.removeTicket(1);
        tr.display();
    }
}

