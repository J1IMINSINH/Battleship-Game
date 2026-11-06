public class Map {
    //Instance Variables
    int size;
    int[][] map;
    char[][] userMap;

    // Setters
    public void setSize(int s) {
        size = s;
        map = new int[s][s];
        userMap = new char[s][s];

        for (int i = 0; i < s; i++){
            for (int j = 0; j < s; j++){
                userMap[i][j] = '0';
            }
        }
    }

    public void setMapCoOr(int longi, int lati) {
        map[longi][lati] = 1;
    }

    public void setMapCoOr(int longi, int lati, int value){
        map[longi][lati] = value;
    }

    public void setUserMap(int longi, int lati) {
        userMap[longi][lati] = 'O';
    }

    public void setUserMap(int longi, int lati, char value){
        userMap[longi][lati] = value;
    }

    // Getters
    public int getSize() {
        return size;
    }

    public int getMap(int longi, int lati) {
        return map[longi][lati];
    }

    public char getUserMap(int longi, int lati) {
        return userMap[longi][lati];
    }

    public void getMap() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(" " + map[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void getUserMap() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(" " + userMap[i][j] + " ");
            }
            System.out.println();
        }
    }
}
