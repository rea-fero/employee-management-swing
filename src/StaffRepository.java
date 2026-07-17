import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StaffRepository{
    private static final String FILE_NAME="staff.dat";

    //Reads all staff members from the file and returns them as a list
    public List<Staff> getAllStaff(){
        List<Staff> list=new ArrayList<>();
        File file=new File(FILE_NAME);

        if(!file.exists()){
            return list;
        }

        try(BufferedReader br=new BufferedReader(new FileReader(file))){
            String line;
            while((line=br.readLine())!=null){
                if(line.trim().isEmpty()){
                    continue;
                }
                Staff staff=parseLine(line);
                if(staff!=null){
                    list.add(staff);
                }
            }
        }catch (IOException ex){
            ex.printStackTrace();
        }
        return list;
    }

    //Converts one CSV line from the file into a Staff Object
    private Staff parseLine(String line){
        String[] parts=line.split(";",-1);
        if(parts.length<9){
            return null;
        }
        return new Staff(parts[0],parts[1],parts[2],parts[3],parts[4],parts[5],parts[6],Double.parseDouble(parts[7]),parts[8]);
    }

    //Converts a Staff object into one CSV line,ready to be written to the file
    private String toCsvLine(Staff staff){
        return String.join(";",
        staff.getId(),
        staff.getFirstName(),
        staff.getLastName(),
        staff.getBirthDate(),
        staff.getEmail(),
        staff.getAddress(),
        staff.getPhoneNumber(),
        String.valueOf(staff.getSalary()),
        staff.getEducationLevel());
    }

    //Overwrites the file with the given list of staff members
    private void saveAll(List<Staff> staffList){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(FILE_NAME))){
            for(Staff staff: staffList){
                bw.write(toCsvLine(staff));
                bw.newLine();
            }

        }catch(IOException ex){
            ex.printStackTrace();
        }
    }

    //Adds a new staff member.Returns false if the ID already exists
    public boolean addStaff(Staff staff){
        List<Staff> all=getAllStaff();

        for(Staff s: all){
            if(s.getId().equalsIgnoreCase(staff.getId())){
                return false;
            }
        }
        all.add(staff);
        saveAll(all);
        return true;
    }

    //Searches for a staff member by ID.Returns null if not found.
    public Staff findById(String id){
        List <Staff> all=getAllStaff();
        for(Staff s: all){
            if(s.getId().equalsIgnoreCase(id)){
                return s;
            }
        }
        return null;
    }
    //Updates an existing staff member's data.Returns false if not found.
    public boolean updateStaff(Staff updatedStaff){
        List<Staff> all=getAllStaff();
        boolean found=false;

        for(int i=0;i<all.size();i++){
            if(all.get(i).getId().equalsIgnoreCase(updatedStaff.getId())){
                all.set(i,updatedStaff);
                found=true;
                break;
            }
        }
        if(found){
            saveAll(all);
        }
        return found;
    }

    //Removes a staff member by ID.Returns true if removed successfully.
    public boolean removeStaff(String id){
        List<Staff> all=getAllStaff();
        boolean removed=all.removeIf(s->s.getId().equalsIgnoreCase(id));
        if(removed){
            saveAll(all);
        }
        return removed;
    }

}