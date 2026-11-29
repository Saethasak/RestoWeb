public class Tag{
    private String nameTag;
    //Tag initiate tag Name
    public Tag(String nameTag){
        this.nameTag = nameTag;
    }
    //getter Name
    public String getNameTag(){
        return nameTag;
    }
    //Reason why @Name12121212 wont be inside on printAllingredient Method
    @Override
    public String toString(){
        return nameTag;
    }
}