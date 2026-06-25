package com.example.data

import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val workerDao: WorkerDao,
    private val jobDao: JobDao
) {
    val allWorkers: Flow<List<WorkerEntity>> = workerDao.getAllWorkers()
    val featuredWorkers: Flow<List<WorkerEntity>> = workerDao.getFeaturedWorkers()
    val allJobs: Flow<List<JobEntity>> = jobDao.getAllJobs()

    suspend fun insertWorker(worker: WorkerEntity) = workerDao.insertWorker(worker)
    suspend fun insertJob(job: JobEntity) = jobDao.insertJob(job)
    suspend fun insertWorkers(workers: List<WorkerEntity>) = workerDao.insertWorkers(workers)
}
