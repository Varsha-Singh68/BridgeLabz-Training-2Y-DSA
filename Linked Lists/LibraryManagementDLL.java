package linked_lists;

class Book{
    String title,author,genre,status;
    int id;
    Book next,prev;
    Book(String t,String a,String g,int id,String s){
        title=t;author=a;genre=g;this.id=id;status=s;
    }
}
public class LibraryManagementDLL{
    Book head=null,tail=null;

    void addBeginning(String t,String a,String g,int id,String s){
        Book n=new Book(t,a,g,id,s);
        if(head==null)head=tail=n;
        else{n.next=head;head.prev=n;head=n;}
    }

    void addEnd(String t,String a,String g,int id,String s){
        Book n=new Book(t,a,g,id,s);
        if(head==null)head=tail=n;
        else{tail.next=n;n.prev=tail;tail=n;}
    }

    void addAtPosition(String t,String a,String g,int id,String s,int pos){
        if(pos==1){addBeginning(t,a,g,id,s);return;}
        Book temp=head;
        for(int i=1;temp!=null&&i<pos-1;i++)temp=temp.next;
        if(temp==null)return;
        Book n=new Book(t,a,g,id,s);
        n.next=temp.next;
        n.prev=temp;
        if(temp.next!=null)temp.next.prev=n;
        else tail=n;
        temp.next=n;
    }

    void remove(int id){
        Book temp=head;
        while(temp!=null&&temp.id!=id)temp=temp.next;
        if(temp==null)return;
        if(temp==head)head=temp.next;
        if(temp==tail)tail=temp.prev;
        if(temp.prev!=null)temp.prev.next=temp.next;
        if(temp.next!=null)temp.next.prev=temp.prev;
    }

    void search(String title,String author){
        for(Book temp=head;temp!=null;temp=temp.next)
            if((title!=null&&temp.title.equalsIgnoreCase(title))||
               (author!=null&&temp.author.equalsIgnoreCase(author)))
                System.out.println(temp.title+" "+temp.author+" "+temp.genre+" "+temp.id+" "+temp.status);
    }

    void updateStatus(int id,String newStatus){
        for(Book temp=head;temp!=null;temp=temp.next)
            if(temp.id==id){temp.status=newStatus;return;}
    }

    void displayForward(){
        for(Book temp=head;temp!=null;temp=temp.next)
            System.out.println(temp.title+" "+temp.author+" "+temp.genre+" "+temp.id+" "+temp.status);
    }

    void displayReverse(){
        for(Book temp=tail;temp!=null;temp=temp.prev)
            System.out.println(temp.title+" "+temp.author+" "+temp.genre+" "+temp.id+" "+temp.status);
    }

    int count(){
        int c=0;
        for(Book temp=head;temp!=null;temp=temp.next)c++;
        return c;
    }

    public static void main(String[] args){
        LibraryManagementDLL lib=new LibraryManagementDLL();
        lib.addEnd("Java","James","Programming",101,"Available");
        lib.addBeginning("DBMS","Korth","Database",102,"Available");
        lib.displayForward();
        lib.updateStatus(101,"Issued");
        lib.search("Java",null);
        System.out.println("Total Books: "+lib.count());
        lib.displayReverse();
    }
}

