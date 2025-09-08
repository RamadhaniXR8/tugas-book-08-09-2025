public class book {
    private String title;
    private int year;
    private double price;
    
    public book(){
        title = "Bumi";
        year = 2014;
        price = 99000;
    }
    public book(String title,int year,double price){
        this.title=title;
        this.year=year;
        this.price=price;
    }
    
    public String getTitle(){
        return title;
    }
    public void setTitle(){
        this.title=title;
    }
    public int getyear(){
        return year;
    }
    public void setyear(){
        this.year=year;
    }
    public Double getprice(){
        return price;
    }
    public void setprice(){
        this.price=price;
    }

    public void display(){
        System.out.println("Title: "+title);
        System.out.println("Year: "+year);
        System.out.println("Price: "+price);
    }

}
