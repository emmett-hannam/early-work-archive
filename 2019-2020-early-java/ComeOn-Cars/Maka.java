public class Maka {
    private Make[] Makes;
    public Make[] getMake() {return Makes;}
    public void setMake(Make[] make) {this.Makes = make;}
    public String toString() {
        StringBuilder maker = new StringBuilder();
        for ( Make m : Makes ) {
            maker.append("\n" + m.toString() );
        }
        return maker.toString();
    }
}
