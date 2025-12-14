package Default;

public class Oak extends Plant{
    public Oak(){
        //type = "tree"; -> unable to do this because type is private

        size = "large"; //this works because size is protected and is a subclass of plant
    }
}
