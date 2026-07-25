// Week 5: Angular Course Portal - Course Model
export interface Course {
  id: number;
  title: string;
  description: string;
  instructor: string;
  durationHours: number;
  enrolled: boolean;
  rating: number;
}

export interface Student {
  id: number;
  name: string;
  email: string;
  enrolledCourses: number[];
}
