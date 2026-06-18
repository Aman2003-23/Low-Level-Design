package Repository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import Entity.ticket;

public class ticketRepository {
   private static ticketRepository instance = new ticketRepository();
   Map<UUID,ticket> ticketMap=new ConcurrentHashMap<>();

   private ticketRepository() {}
   
   public static ticketRepository getInstance() {
       return instance;
   }

    public ticket save(ticket t){
        ticketMap.put(t.getTicket_id(),t);
        return t;
    }

    public ticket getById(UUID id){
        return ticketMap.get(id);
    }


}
