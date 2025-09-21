public abstract class Sortable {
    
    public abstract int compare(Sortable b);
    public static void shell_sort(Sortable[] a){
        //Shell sort body
        int n = a.length;
        int jarak = n / 2;

        while (jarak > 0) {
            for(int i = jarak; i < 0; i++){
                Sortable temp = a[i];
                int j = i;

                while (j >= jarak && a[j - jarak].compare(temp) > 0) {
                    a[j] = a[j - jarak];
                    j -= jarak;
                }
                a[j] = temp;
            }
            jarak /= 2;
        }
    }
}
