import { FormEvent, useCallback, useEffect, useState } from 'react';
import { createTask, fetchTasks, updateTaskStatus } from './api';
import type { Task, TaskStatus } from './types';
import { TASK_STATUSES } from './types';
import './App.css';

function formatCreatedAt(value: string): string {
  return new Date(value).toLocaleString();
}

function App() {
  const [tasks, setTasks] = useState<Task[]>([]);
  const [name, setName] = useState('');
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const loadTasks = useCallback(async () => {
    setError(null);
    try {
      const data = await fetchTasks();
      setTasks(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to load tasks');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    void loadTasks();
  }, [loadTasks]);

  async function handleCreate(event: FormEvent) {
    event.preventDefault();
    const trimmed = name.trim();
    if (!trimmed) {
      return;
    }

    setSubmitting(true);
    setError(null);
    try {
      const created = await createTask(trimmed);
      setTasks((current) => [created, ...current]);
      setName('');
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to create task');
    } finally {
      setSubmitting(false);
    }
  }

  async function handleStatusChange(id: string, status: TaskStatus) {
    setError(null);
    try {
      const updated = await updateTaskStatus(id, status);
      setTasks((current) =>
        current.map((task) => (task.id === id ? updated : task)),
      );
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to update status');
    }
  }

  return (
    <div className="page">
      <header className="header">
        <h1>Taskflow</h1>
        <p>Simple task management</p>
      </header>

      <section className="panel">
        <h2>Create task</h2>
        <form className="create-form" onSubmit={handleCreate}>
          <input
            type="text"
            value={name}
            onChange={(event) => setName(event.target.value)}
            placeholder="Task name"
            aria-label="Task name"
            disabled={submitting}
          />
          <button type="submit" disabled={submitting || !name.trim()}>
            {submitting ? 'Creating…' : 'Add task'}
          </button>
        </form>
      </section>

      {error && <p className="error">{error}</p>}

      <section className="panel">
        <h2>Tasks</h2>
        {loading ? (
          <p className="muted">Loading…</p>
        ) : tasks.length === 0 ? (
          <p className="muted">No tasks yet. Create one above.</p>
        ) : (
          <ul className="task-list">
            {tasks.map((task) => (
              <li key={task.id} className="task-item">
                <div className="task-main">
                  <strong>{task.name}</strong>
                  <span className="meta">Created {formatCreatedAt(task.createdAt)}</span>
                </div>
                <label className="status-control">
                  <span className="sr-only">Status for {task.name}</span>
                  <select
                    value={task.status}
                    onChange={(event) =>
                      void handleStatusChange(task.id, event.target.value as TaskStatus)
                    }
                    className={`status status-${task.status.toLowerCase()}`}
                  >
                    {TASK_STATUSES.map((status) => (
                      <option key={status} value={status}>
                        {status}
                      </option>
                    ))}
                  </select>
                </label>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  );
}

export default App;
