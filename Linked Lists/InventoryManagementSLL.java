package linked_lists;

class Item{
    String name;
    int id,quantity;
    double price;
    Item next;
    Item(String name,int id,int quantity,double price){
        this.name=name;
        this.id=id;
        this.quantity=quantity;
        this.price=price;
    }
}
public class InventoryManagementSLL{
    Item head=null;

    void addBeginning(String name,int id,int q,double p){
        Item n=new Item(name,id,q,p);
        n.next=head;
        head=n;
    }

    void addEnd(String name,int id,int q,double p){
        Item n=new Item(name,id,q,p);
        if(head==null)head=n;
        else{
            Item temp=head;
            while(temp.next!=null)temp=temp.next;
            temp.next=n;
        }
    }

    void addAtPosition(String name,int id,int q,double p,int pos){
        if(pos==1){addBeginning(name,id,q,p);return;}
        Item temp=head;
        for(int i=1;temp!=null&&i<pos-1;i++)temp=temp.next;
        if(temp==null)return;
        Item n=new Item(name,id,q,p);
        n.next=temp.next;
        temp.next=n;
    }

    void remove(int id){
        if(head==null)return;
        if(head.id==id){head=head.next;return;}
        Item temp=head;
        while(temp.next!=null&&temp.next.id!=id)temp=temp.next;
        if(temp.next!=null)temp.next=temp.next.next;
    }

    void updateQuantity(int id,int newQ){
        for(Item temp=head;temp!=null;temp=temp.next)
            if(temp.id==id){temp.quantity=newQ;return;}
    }

    void search(int id,String name){
        for(Item temp=head;temp!=null;temp=temp.next)
            if((id!=-1&&temp.id==id)||(name!=null&&temp.name.equalsIgnoreCase(name)))
                System.out.println(temp.name+" "+temp.id+" "+temp.quantity+" "+temp.price);
    }

    double totalValue(){
        double sum=0;
        for(Item temp=head;temp!=null;temp=temp.next)
            sum+=temp.quantity*temp.price;
        return sum;
    }

    void sortByName(){
        for(Item i=head;i!=null;i=i.next)
            for(Item j=i.next;j!=null;j=j.next)
                if(i.name.compareToIgnoreCase(j.name)>0){
                    String tn=i.name;int tid=i.id,tq=i.quantity;double tp=i.price;
                    i.name=j.name;i.id=j.id;i.quantity=j.quantity;i.price=j.price;
                    j.name=tn;j.id=tid;j.quantity=tq;j.price=tp;
                }
    }

    void sortByPrice(){
        for(Item i=head;i!=null;i=i.next)
            for(Item j=i.next;j!=null;j=j.next)
                if(i.price>j.price){
                    String tn=i.name;int tid=i.id,tq=i.quantity;double tp=i.price;
                    i.name=j.name;i.id=j.id;i.quantity=j.quantity;i.price=j.price;
                    j.name=tn;j.id=tid;j.quantity=tq;j.price=tp;
                }
    }

    void display(){
        for(Item temp=head;temp!=null;temp=temp.next)
            System.out.println(temp.name+" "+temp.id+" "+temp.quantity+" "+temp.price);
    }

    public static void main(String[] args){
        InventoryManagementSLL inv=new InventoryManagementSLL();
        inv.addEnd("Pen",101,50,10);
        inv.addEnd("Book",102,30,50);
        inv.addBeginning("Pencil",103,100,5);
        inv.display();
        System.out.println("Total Value: "+inv.totalValue());
        inv.sortByName();
        inv.display();
    }
}
