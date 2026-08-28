package org.example.Controller;

import org.example.DTO.InsertRequest;
import org.example.DTO.ResponseData;
import org.example.Service.LRUService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cache")
public class LRUController {

    @Autowired
    LRUService service;

    @PostMapping
    public ResponseEntity<ResponseData> addCacheData(@RequestBody InsertRequest insertRequest){

        if(insertRequest == null){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseData(false,"request is empty",null));
        }

        Boolean isInserted = service.insertLRUCacheData(insertRequest);


        if(!isInserted){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseData(false,"Not Inserted",null));
        }
        return  ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseData(isInserted,"Data Inserted",insertRequest.key()));

    }

    @GetMapping("{key}")
    public ResponseEntity<ResponseData> getLRUKey(@RequestParam String key)
    {

        if(key.isEmpty()){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseData(false,"Empty key",null));
        }

        boolean lruKey = service.getLRUKey(key);

        if(!lruKey){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseData(false,"Not Found",null));
        }
        return  ResponseEntity.status(HttpStatus.FOUND)
                .body(new ResponseData(lruKey,"Found",key));
    }

    @DeleteMapping
    public  ResponseEntity<ResponseData> deteleKey(@RequestParam String key){
        if(key.isEmpty()){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseData(false,"Empty key",null));
        }

        boolean lruKey = service.deleteLRUKey(key);

        if(!lruKey){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseData(false,"Not Deleted",null));
        }
        return  ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseData(lruKey,"Deleted",key));

    }


    @GetMapping
    public ResponseEntity<ResponseData> getallData()
    {
        boolean lrudata = service.deleteData();

        if(!lrudata){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ResponseData(false,"Not Deleted",null));
        }
        return  ResponseEntity.status(HttpStatus.OK)
                .body(new ResponseData(lrudata,"Deleted","cleared"));
    }
}
