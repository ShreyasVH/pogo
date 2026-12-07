package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.Type;

import models.Item;
import java.util.List;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import play.db.jpa.JPAApi;

public class ItemRepository
{
	private final JPAApi jpaApi;

    @Inject
    public ItemRepository
	(
		JPAApi jpaApi
	)
    {
        this.jpaApi = jpaApi;
    }

	public CompletionStage<List<Item>> getAll()
	{
//		return CompletableFuture.supplyAsync(() -> {
//			List<Item> items;
//
//			try
//			{
//				items = this.db.find(Item.class).orderBy("id ASC").findList();
//			}
//			catch(Exception ex)
//			{
//				String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//				throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//			}
//
//			return items;
//		}, this.databaseExecutionContext);
		return null;
	}

	public Item get(Long id)
	{
//		Item item = null;
//
//		try
//		{
//			item = this.db.find(Item.class).where().eq("id", id).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return item;
		return null;
	}
}