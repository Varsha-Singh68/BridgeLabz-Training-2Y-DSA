package linked_lists;

class Friend{
    int id;
    Friend next;
    Friend(int id){this.id=id;}
}
class User{
    int id,age;
    String name;
    Friend friends;
    User next;
    User(int id,String name,int age){
        this.id=id;this.name=name;this.age=age;
    }
}
public class SocialMediaSLL{
    User head=null;

    void addUser(int id,String name,int age){
        User n=new User(id,name,age);
        n.next=head;
        head=n;
    }

    User findUser(int id){
        for(User temp=head;temp!=null;temp=temp.next)
            if(temp.id==id)return temp;
        return null;
    }

    void addFriend(int id1,int id2){
        User u1=findUser(id1),u2=findUser(id2);
        if(u1==null||u2==null)return;
        Friend f1=new Friend(id2);
        f1.next=u1.friends;
        u1.friends=f1;
        Friend f2=new Friend(id1);
        f2.next=u2.friends;
        u2.friends=f2;
    }

    void removeFriend(int id1,int id2){
        User u1=findUser(id1),u2=findUser(id2);
        if(u1==null||u2==null)return;
        u1.friends=removeFromList(u1.friends,id2);
        u2.friends=removeFromList(u2.friends,id1);
    }

    Friend removeFromList(Friend head,int id){
        if(head==null)return null;
        if(head.id==id)return head.next;
        Friend temp=head;
        while(temp.next!=null&&temp.next.id!=id)temp=temp.next;
        if(temp.next!=null)temp.next=temp.next.next;
        return head;
    }

    void mutualFriends(int id1,int id2){
        User u1=findUser(id1),u2=findUser(id2);
        if(u1==null||u2==null)return;
        for(Friend f1=u1.friends;f1!=null;f1=f1.next)
            for(Friend f2=u2.friends;f2!=null;f2=f2.next)
                if(f1.id==f2.id)System.out.println("Mutual Friend ID: "+f1.id);
    }

    void displayFriends(int id){
        User u=findUser(id);
        if(u==null)return;
        for(Friend f=u.friends;f!=null;f=f.next)
            System.out.println("Friend ID: "+f.id);
    }

    void search(int id,String name){
        for(User temp=head;temp!=null;temp=temp.next)
            if((id!=-1&&temp.id==id)||(name!=null&&temp.name.equalsIgnoreCase(name)))
                System.out.println(temp.id+" "+temp.name+" "+temp.age);
    }

    void countFriends(int id){
        User u=findUser(id);
        int c=0;
        for(Friend f=u.friends;f!=null;f=f.next)c++;
        System.out.println("Total Friends: "+c);
    }

    public static void main(String[] args){
        SocialMediaSLL sm=new SocialMediaSLL();
        sm.addUser(1,"Aman",20);
        sm.addUser(2,"Riya",21);
        sm.addUser(3,"Karan",22);
        sm.addFriend(1,2);
        sm.addFriend(1,3);
        sm.displayFriends(1);
        sm.mutualFriends(2,3);
        sm.countFriends(1);
    }
}

