package com.lms.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.lms.model.Learner;
import com.lms.modelType.Status;

@Repository
public interface LearnerRepository extends MongoRepository<Learner, String> {

	Optional<Learner> findByEmail(String email);

	boolean existsByEmail(String email);

	
	@Query("""
		    {
		      $and: [
		        { $or: [
		            { name: { $regex: ?0, $options: 'i' } },
		            { email: { $regex: ?0, $options: 'i' } }
		        ]},
		        { emailVerified: { $in: ?1 } },
		        { status: { $in: ?2 } }
		      ]
		    }
		    """)
		    Page<Learner> searchLearners(
		            String search,
		            Boolean[] emailVerified,
		            Status[] status,
		            Pageable pageable
		    );


}
