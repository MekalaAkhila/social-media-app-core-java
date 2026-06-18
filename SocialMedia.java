import java.util.ArrayList;
public class SocialMedia {
    public static void main(String[] args) {
        SocialMediaServices  socialmedia=new SocialMediaServices();
        socialmedia.register("akhila", "akhila123");
        socialmedia.register("sneha", "sneha123");
        socialmedia.login("akhila", "akhila123");
        socialmedia.createPost( "hello world");
        socialmedia.createPost("welcome to my profile");
        socialmedia.viewprofile("sneha");
        socialmedia.logout();
        socialmedia.login("sneha", "sneha123");
        socialmedia.createPost( "hi everyone");
        socialmedia.createPost("hello followers");
        socialmedia.showPosts(); 
        socialmedia.viewprofile("akhila"); 
        socialmedia.deletepost(0) ;
       
        socialmedia.likepost(2);
        socialmedia.viewprofile("sneha");
        socialmedia.commentpost(1, "this is a great post!");
        socialmedia.follow("akhila");
        socialmedia.viewprofile("akhila");

        
    }
    
}
 class User{
    String username;
    String password;
    int followers;
    ArrayList<String> following=new ArrayList<>();
    public User(String name, String  password){
        this.username=name;
        this.password=password;
        this.followers=0;
    }

}
class Post{
    int postId;
    String author;
    String content;
    int likes;
    ArrayList<String> comments=new ArrayList<>();
    ArrayList<String> likedUsers=new ArrayList<>();
    Post(String username ,String content,int postId){
        this.author=username;
        this.content=content;
        this.postId=postId;
    }
}
class SocialMediaServices{
    
    int postIdcount=1;
    ArrayList<User> users=new ArrayList<>();
    ArrayList<Post> posts=new ArrayList<>();
    String loggedUser=null;
    public void register(String name,String password){
        for(User u:users){
            if(u.username.equals(name)){
                System.out.println("username already exists");
                return;
            }
        }
        users.add(new User(name,password));
        System.out.println(name+"registered");

    }
    public boolean login(String name,String password){
        for(User u:users){
            if(u.username.equals(name) && u.password.equals(password)){
                loggedUser=name;
                System.out.println(" logged in successfully");
                return true;
            }
            
        }
        System.out.println("invalid credentials");
        return false;
    }
    public void createPost( String content){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        
        posts.add(new Post(loggedUser,content,postIdcount++));
        System.out.println("post created successfully");   
    }
    public void showPosts(){
        if(posts.size()==0){
            System.out.println("no posts available");
            return;
        }
        System.out.println("=====ALL POSTS=====");
        
        for(Post p:posts){
            System.out.println("Post ID: "+p.postId);
            System.out.println("Author: "+p.author);
            System.out.println("Content: "+p.content);         
            System.out.println("Likes: "+p.likes);
            System.out.println("Comments:");
            for(String c:p.comments){
                System.out.println(c);
            }
            System.out.println("-----");
        }
    }
    public void logout(){
        loggedUser=null;
        System.out.println("looged Out successfully");
    }
    public void changePassword(String oldPassword,String newPassword){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        for(User u:users){
            if(u.username.equals(loggedUser) && u.password.equals(oldPassword)){
                u.password=newPassword;
                System.out.println("password changed successfully");
                return;
            }
        }
        System.out.println("invalid old password");
    }
    public void viewprofile(String username){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        System.out.println("=====PROFILE====");
        boolean userFound=false;
        for(User u:users){
            if(u.username.equals(username)){
                userFound=true;
                System.out.println("Username: " + u.username);
                System.out.println("Followers: " + u.followers);
                break;
            }
        }
        if(!userFound){
            System.out.println("user not found");
            return;
        }
        int count=0;
        for(Post p:posts){
            if(p.author.equals(username)){
                count++;
            }
        }
        System.out.println("Total Posts:"+count);
        System.out.println("Posts:");
        for(Post p:posts){
            if(p.author.equals(username)){
                System.out.println(p.content);
                System.out.println("Likes: " + p.likes);
                System.out.println("Comments:");
                if(p.comments.isEmpty()){
                    System.out.println("No comments yet.");
                }
                for(String c:p.comments){
                    System.out.println(c);  
                }

            }
        }
    }
    public void deletepost(int postId){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
       }

            boolean deleted=posts.removeIf(p->p.postId==postId &&p.author.equals(loggedUser));

        if(deleted)
            System.out.println("post deleted successfully");

        else
            System.out.println("post not found or you are not the author");
    }
    public void likepost(int postId){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        for(Post p:posts){
            if(p.postId==postId && !p.likedUsers.contains(loggedUser)){
                p.likes++;
                p.likedUsers.add(loggedUser);
                System.out.println("post liked successfully");
                return;
            }
        }
        System.out.println("post not found");
    }
    public void unlikepost(int postId){
       if(loggedUser==null){
            System.out.println("please login first");
            return;
        }

        for(Post p:posts){

            if(p.postId==postId){
                if(!p.likedUsers.contains(loggedUser)){
                    System.out.println("you haven't liked this post");
                    return;
                }

                p.likes--;

                p.likedUsers.remove(loggedUser);

                System.out.println("post unliked successfully");

                return;
            }
        }

        System.out.println("post not found");
    }

    public void commentpost(int postId,String comment){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        for(Post p:posts){
            if(p.postId==postId){
                System.out.println(loggedUser+" commented on post "+postId+": "+comment);
                p.comments.add(loggedUser+": "+comment);
                return;
            }
        }
        System.out.println("post not found");
    }
     public void follow(String username){
        

        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }

        if(username.equals(loggedUser)){
            System.out.println("you cannot follow yourself");
            return;
        }

        User currentUser=null;
        User targetUser=null;

        for(User u:users){

            if(u.username.equals(loggedUser)){
                currentUser=u;
            }
        

            if(u.username.equals(username)){
                targetUser=u;
            }
        }

        if(targetUser==null){
            System.out.println("user not found");
            return;
        }

        if(currentUser.following.contains(username)){
            System.out.println("you are already following "+username);
            return;
        }

        currentUser.following.add(username);

        targetUser.followers++;

        System.out.println(loggedUser+" followed "+username);
    }
    public void unfollow(String username){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }

        if(username.equals(loggedUser)){
            System.out.println("you cannot unfollow yourself");
            return;
        }

        User currentUser=null;
        User targetUser=null;

        for(User u:users){

            if(u.username.equals(loggedUser)){
                currentUser=u;
            }
        

            if(u.username.equals(username)){
                targetUser=u;
            }
        }

        if(targetUser==null){
            System.out.println("user not found");
            return;
        }

        if(!currentUser.following.contains(username)){
            System.out.println("you are not following "+username);
            return;
        }

        currentUser.following.remove(username);

        targetUser.followers--;

        System.out.println(loggedUser+" unfollowed "+username);
    }
    public void searchUser(String username){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        for(User u:users){
            if(u.username.equals(username)){
                System.out.println("user found: "+username);
                return;
            }
        }
        System.out.println("user not found");
    }
    public void editPost(int postId,String newContent){
        if(loggedUser==null){
            System.out.println("please login first");
            return;
        }
        for(Post p:posts){
            if(p.postId==postId && p.author.equals(loggedUser)){
                p.content=newContent;
                System.out.println("post edited successfully");
                return;
            }
        }
        System.out.println("post not found");
    }

}

