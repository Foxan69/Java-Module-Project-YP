class Race {
    String leader = "";
    int distance = 0;
    void newLeader(Car car){
        int newDistance = 24 * car.speed;
        if (distance < newDistance) {
            distance = newDistance;
            leader = car.name;
        }

    }
}
