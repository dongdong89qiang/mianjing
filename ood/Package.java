/*
There are small, medium, and large packages and small, medium, and large storage locations.
If you'd like/time remains, you can extend the solution to allow smaller packages to go into larger locations, but not the other way around.
add_package(package_size, package_id):  returns location_id
get_package_location(package_id): returns location_id, location_size
https://app.notion.com/p/ood-hashmap-queue-429171a0679380c39f86dcce94207d89?v=350171a0679380b9b41d000c4182fbe3&source=copy_link
干用数据结构，用了2个HashMap
*/
import java.util.*;

class Location {
    String locationId;
    String locationSize;

    Location(String locationId, String locationSize) {
        this.locationId = locationId;
        this.locationSize = locationSize;
    }
}

class Package {
    Map<String, Deque<String>> available;
    Map<String, Location> occupied;

    Package() {
        available = new HashMap<>();
        occupied = new HashMap<>();

        available.put("small", new ArrayDeque<>());
        available.put("medium", new ArrayDeque<>());
        available.put("large", new ArrayDeque<>());

        for (int i = 1; i <= 3; i++) {
            available.get("small").addLast("small" + i);
            available.get("medium").addLast("medium" + i);
            available.get("large").addLast("large" + i);
        }
    }

    Location getPackage(String packageId) {
        return occupied.get(packageId);
    }

    String addPackage(String packageSize, String packageId) {
        if (occupied.containsKey(packageId)) {
            return null;
        }

        Deque<String> queue = available.get(packageSize);
        if (queue == null || queue.isEmpty()) {
            return null;
        }

        String locationId = queue.pollFirst();
        occupied.put(packageId, new Location(locationId, packageSize));
        return locationId;
    }


      String[] sizes = {"small", "medium", "large"};
     String addPackage2(String packageSize, String packageId) {
        if (occupied.containsKey(packageId)) {
            return null;
        }

     int start;
  switch (packageSize) {
    case "small":
        start = 0;
        break;
    case "medium":
        start = 1;
        break;
    case "large":
        start = 2;
        break;
    default:
        return null;
}
for(int i=start;i<sizes.length;i++){
  String locationSize = sizes[i];
   Deque<String> queue=available.get(locationSize);
   if(!queue.isEmpty()){
    String locationId=queue.pollFirst();
   occupied.put(packageId, new Location(locationId,locationSize));
   return locationId;
   }
}
     return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Package storage = new Package();

        String locationId = storage.addPackage("medium", "package-101");
        System.out.println("Allocated location: " + locationId);

        Location location = storage.getPackage("package-101");
        if (location != null) {
            System.out.println("Package package-101 is in "
                    + location.locationId + " (" + location.locationSize + ")");
        }
    }
}
