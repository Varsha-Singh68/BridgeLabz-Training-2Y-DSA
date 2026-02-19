package linked_lists;

class Movie{
    String title,director;
    int year;
    double rating;
    Movie next,prev;
    Movie(String t,String d,int y,double r){
        title=t;director=d;year=y;rating=r;
    }
}
public class MovieManagementDLL{
    Movie head,tail;

    void addBeginning(String t,String d,int y,double r){
        Movie n=new Movie(t,d,y,r);
        if(head==null)head=tail=n;
        else{n.next=head;head.prev=n;head=n;}
    }

    void addEnd(String t,String d,int y,double r){
        Movie n=new Movie(t,d,y,r);
        if(head==null)head=tail=n;
        else{tail.next=n;n.prev=tail;tail=n;}
    }

    void addAtPosition(String t,String d,int y,double r,int pos){
        if(pos==1){addBeginning(t,d,y,r);return;}
        Movie temp=head;
        for(int i=1;temp!=null&&i<pos-1;i++)temp=temp.next;
        if(temp==null)return;
        Movie n=new Movie(t,d,y,r);
        n.next=temp.next;
        n.prev=temp;
        if(temp.next!=null)temp.next.prev=n;
        else tail=n;
        temp.next=n;
    }

    void remove(String t){
        Movie temp=head;
        while(temp!=null&&!temp.title.equalsIgnoreCase(t))temp=temp.next;
        if(temp==null)return;
        if(temp==head)head=temp.next;
        if(temp==tail)tail=temp.prev;
        if(temp.prev!=null)temp.prev.next=temp.next;
        if(temp.next!=null)temp.next.prev=temp.prev;
    }

    void search(String director,Double rating){
        for(Movie temp=head;temp!=null;temp=temp.next){
            if((director!=null&&temp.director.equalsIgnoreCase(director))||
               (rating!=null&&temp.rating==rating))
                System.out.println(temp.title+" "+temp.director+" "+temp.year+" "+temp.rating);
        }
    }

    void updateRating(String t,double r){
        for(Movie temp=head;temp!=null;temp=temp.next)
            if(temp.title.equalsIgnoreCase(t)){temp.rating=r;return;}
    }

    void displayForward(){
        for(Movie temp=head;temp!=null;temp=temp.next)
            System.out.println(temp.title+" "+temp.director+" "+temp.year+" "+temp.rating);
    }

    void displayReverse(){
        for(Movie temp=tail;temp!=null;temp=temp.prev)
            System.out.println(temp.title+" "+temp.director+" "+temp.year+" "+temp.rating);
    }

    public static void main(String[] args){
        MovieManagementDLL m=new MovieManagementDLL();
        m.addBeginning("Inception","Nolan",2010,9.0);
        m.addEnd("Avatar","Cameron",2009,8.5);
        m.addAtPosition("Titanic","Cameron",1997,8.8,2);
        m.displayForward();
        m.updateRating("Avatar",9.2);
        m.search("Cameron",null);
        m.displayReverse();
    }
}

