public class driven {
    public static void main(String[] args) {
        card[] table = new card[5]; 
        int count = 0;
        boolean Duplicate = false;
        card[] incoming = { 
            new card("Ace","Spades"), 
            new card("King","Heart"), 
            new card("Queen","Heart"), 
            new card("Ace","Spades"), 
            new card("Ten","Clubs")
        };
        for(card next: incoming)
        {
            boolean isDuplicate = false;
            for (int i = 0; i < count; i++) 
            {
                if(next.equals(table[i]))
                {
                    isDuplicate = true;
                    if(!Duplicate)
                    {
                        System.out.println("Duplicate found: " + next);
                        Duplicate = true;
                    }
                    break;
                }
            }
            if (!isDuplicate) {
                table[count] = next;
                count++;
            }
        }
    }
}
