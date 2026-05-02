package com.Destination.DestinationService.Repository;

import co.elastic.clients.elasticsearch.ml.Page;
import com.Destination.DestinationService.Document.DestinationDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.UUID;

public interface DestinationSearchRepository extends ElasticsearchRepository<DestinationDocument , UUID> {

}
