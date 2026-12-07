package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.Event;
import models.EventForm;
import models.Form;

import models.Type;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import java.util.Map;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import play.db.jpa.JPAApi;
import requests.forms.FilterRequest;
import responses.FilterResponse;

public class EventFormRepository
{
    private final JPAApi jpaApi;

    @Inject
    public EventFormRepository
        (
            JPAApi jpaApi
        )
    {
        this.jpaApi = jpaApi;
    }

    public List<EventForm> save(List<EventForm> forms)
    {
//        try
//        {
//            this.db.saveAll(forms);
//            return forms;
//        }
//        catch(Exception ex)
//        {
//            String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//            throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//        }
        return null;
    }

    public List<EventForm> getByEventId(Long id)
    {
//        List<EventForm> forms = new ArrayList<>();
//        try
//        {
//            forms = this.db.find(EventForm.class).where().eq("eventId", id).findList();
//        }
//        catch(Exception ex)
//        {
//            String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//            throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//        }
//        return forms;
        return null;
    }

    public void delete(List<EventForm> forms)
    {
//        try
//        {
//            this.db.deleteAll(forms);
//        }
//        catch(Exception ex)
//        {
//            String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//            throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//        }
    }
}