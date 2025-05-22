import java.util.*;

public class ElectronicBook extends Book implements Comparable {
    private MyDate expiryDate;

    public ElectronicBook(String title, int price, String[] authors, MyDate expiryDate) {
        super(title, (int) (((double) 7 / (double) 9) * (double) price), authors);
        this.expiryDate = expiryDate;
    }

    public int getPriceInCents() {
        return super.getPriceInCents();
    }

    public MyDate getExpiryDate() {
        return this.expiryDate;
    }

    public int compareTo(Object another) {
        if (another instanceof ElectronicBook) {
            ElectronicBook eb = (ElectronicBook) another;
            String thisTitle = super.getTitle();
            String anotherTitle = eb.getTitle();

            if (!thisTitle.equals(anotherTitle)) {
                return thisTitle.compareTo(anotherTitle);
            } else {
                List<String> thisAuthors = new ArrayList<>(Arrays.asList(super.getAuthors()));
                Collections.sort(thisAuthors);
                List<String> anotherAuthors = new ArrayList<>(Arrays.asList(eb.getAuthors()));
                Collections.sort(anotherAuthors);


                if (thisAuthors.size() > anotherAuthors.size()) {
                    return 1;
                } else if (thisAuthors.size() < anotherAuthors.size()) {
                    return -1;
                } else {
                    int minLength = Math.min(thisAuthors.size(), anotherAuthors.size());

                    for (int i = 0; i < minLength; i++) {
                        int cmp = thisAuthors.get(i).compareTo(anotherAuthors.get(i));
                        if (cmp != 0) {
                            return cmp;
                        }
                    }
                }
            }
            return this.expiryDate.compareTo(eb.getExpiryDate());
        }
        return 0;
    }

    public boolean equals(Object another) {
        if (another instanceof ElectronicBook) {
            ElectronicBook eb = (ElectronicBook) another;
            if (super.equals(eb) && this.expiryDate.equals(eb.getExpiryDate())) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("%s : %s", super.getTitle(), this.expiryDate);
    }

}
