import java.util.Objects;

public class Store {
    String owner;
    int sales;

    public Store(){
        this.owner = "";
        this.sales = 0;
    }

    public Store(String owner, int sales) {
        this.owner = owner;
        this.sales = sales;
    }

    public Store(Store s){
        this.owner = s.owner;
        this.sales = s.sales;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getSales() {
        return sales;
    }

    public void setSales(int sales) {
        this.sales = sales;
    }

    public Store copyInstance(){
        return new Store(this);
    }

    @Override
    public boolean equals(Object o){
        if (this == o)
            return true;
        if (!(o instanceof Store))
            return false;
        Store s = (Store) o;
        return Objects.equals(this.owner, s.owner);
    }

    public String toString() {
        return String.format("%s (sales=%d)", owner, sales);
    }
}
