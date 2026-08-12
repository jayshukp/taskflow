export type TaskStatus = 'PENDING' | 'RUNNING' | 'COMPLETED' | 'FAILED';

export interface Task {
  id: string;
  name: string;
  status: TaskStatus;
  createdAt: string;
}

export const TASK_STATUSES: TaskStatus[] = [
  'PENDING',
  'RUNNING',
  'COMPLETED',
  'FAILED',
];
